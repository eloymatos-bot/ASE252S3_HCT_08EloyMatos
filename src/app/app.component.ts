import { Component, OnInit, inject } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { firstValueFrom } from 'rxjs';
import { Shipping, ShippingFilters, ShippingInput, ShippingService } from './shipping.service';

function emptyShipping(): ShippingInput {
  return {
    trackingCode: '', senderName: '', recipientName: '', recipientDoc: '',
    contactNumber: '', packageWeight: null, serviceType: '',
    department: '', province: '', district: '', deliveryAddress: '',
    shipmentStatus: 'PENDIENTE'
  };
}

function emptyFilters(): ShippingFilters {
  return { code: '', recipient: '', document: '', department: '', province: '', district: '' };
}

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.component.html',
})
export class AppComponent implements OnInit {
  private readonly api = inject(ShippingService);
  shippings: Shipping[] = [];
  input: ShippingInput = emptyShipping();
  filters: ShippingFilters = emptyFilters();
  editingId: number | null = null;
  showActive = true;
  busy = false;
  error = '';
  message = '';

  ngOnInit(): void { void this.load(); }

  async load(): Promise<void> {
    this.error = '';
    try {
      this.shippings = await firstValueFrom(this.api.list(this.showActive, this.filters));
    } catch {
      this.error = 'No se pudieron cargar los envíos. Revisa el backend.';
    }
  }

  edit(shipping: Shipping): void {
    this.editingId = shipping.id;
    this.input = {
      trackingCode: shipping.trackingCode,
      senderName: shipping.senderName,
      recipientName: shipping.recipientName,
      recipientDoc: shipping.recipientDoc,
      contactNumber: shipping.contactNumber,
      packageWeight: shipping.packageWeight,
      serviceType: shipping.serviceType,
      department: shipping.department,
      province: shipping.province,
      district: shipping.district,
      deliveryAddress: shipping.deliveryAddress,
      shipmentStatus: shipping.shipmentStatus
    };
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  clear(form: NgForm): void {
    this.editingId = null;
    this.input = emptyShipping();
    form.resetForm(this.input);
  }

  async save(form: NgForm): Promise<void> {
    const requiredText = [
      this.input.trackingCode, this.input.senderName, this.input.recipientName,
      this.input.recipientDoc, this.input.contactNumber, this.input.serviceType,
      this.input.department, this.input.province, this.input.district,
      this.input.deliveryAddress, this.input.shipmentStatus
    ];
    if (form.invalid || requiredText.some(value => !value.trim()) ||
        this.input.packageWeight === null || this.input.packageWeight <= 0) {
      this.error = 'Revisa los campos obligatorios y el peso del paquete.';
      return;
    }
    this.busy = true;
    this.error = '';
    this.message = '';
    try {
      const input: ShippingInput = {
        ...this.input,
        trackingCode: this.input.trackingCode.trim(),
        senderName: this.input.senderName.trim(),
        recipientName: this.input.recipientName.trim(),
        recipientDoc: this.input.recipientDoc.trim(),
        contactNumber: this.input.contactNumber.trim(),
        department: this.input.department.trim(),
        province: this.input.province.trim(),
        district: this.input.district.trim(),
        deliveryAddress: this.input.deliveryAddress.trim()
      };
      if (this.editingId === null) {
        await firstValueFrom(this.api.create(input));
        this.message = 'Envío registrado.';
      } else {
        await firstValueFrom(this.api.edit(this.editingId, input));
        this.message = 'Envío actualizado.';
      }
      this.clear(form);
      await this.load();
    } catch {
      this.error = 'No se pudo guardar. Comprueba el código único y los datos ingresados.';
    } finally {
      this.busy = false;
    }
  }

  async changeState(shipping: Shipping): Promise<void> {
    this.error = '';
    this.message = '';
    try {
      await firstValueFrom(shipping.active
        ? this.api.deactivate(shipping.id)
        : this.api.restore(shipping.id));
      this.message = shipping.active ? 'Envío desactivado.' : 'Envío restaurado.';
      await this.load();
    } catch {
      this.error = 'No se pudo cambiar el estado del envío.';
    }
  }

  async download(format: 'pdf' | 'excel'): Promise<void> {
    this.error = '';
    try {
      const file = await firstValueFrom(format === 'pdf'
        ? this.api.exportPdf()
        : this.api.exportExcel());
      const url = URL.createObjectURL(file);
      const link = document.createElement('a');
      link.href = url;
      link.download = format === 'pdf' ? 'envios.pdf' : 'envios.xlsx';
      link.click();
      setTimeout(() => URL.revokeObjectURL(url), 1000);
    } catch {
      this.error = 'No se pudo descargar el reporte.';
    }
  }
}
