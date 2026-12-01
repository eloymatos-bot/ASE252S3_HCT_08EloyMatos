import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';

export interface ShippingInput {
  trackingCode: string;
  senderName: string;
  recipientName: string;
  recipientDoc: string;
  contactNumber: string;
  packageWeight: number | null;
  serviceType: string;
  department: string;
  province: string;
  district: string;
  deliveryAddress: string;
  shipmentStatus: string;
}

export interface Shipping extends ShippingInput {
  id: number;
  registrationDate: string;
  active: boolean;
}

export interface ShippingFilters {
  code: string;
  recipient: string;
  document: string;
  department: string;
  province: string;
  district: string;
}

@Injectable({ providedIn: 'root' })
export class ShippingService {
  private readonly http = inject(HttpClient);
  private readonly url = '/api/shipping';

  list(active: boolean, filters: ShippingFilters) {
    let params = new HttpParams().set('active', active);
    for (const [key, value] of Object.entries(filters)) {
      if (value.trim()) params = params.set(key, value.trim());
    }
    return this.http.get<Shipping[]>(this.url, { params });
  }

  create(input: ShippingInput) {
    return this.http.post<Shipping>(this.url, input);
  }

  edit(id: number, input: ShippingInput) {
    return this.http.put<Shipping>(`${this.url}/${id}`, input);
  }

  deactivate(id: number) {
    return this.http.patch<Shipping>(`${this.url}/${id}/deactivate`, {});
  }

  restore(id: number) {
    return this.http.patch<Shipping>(`${this.url}/${id}/restore`, {});
  }

  exportPdf() {
    return this.http.get(`${this.url}/export/pdf`, { responseType: 'blob' });
  }

  exportExcel() {
    return this.http.get(`${this.url}/export/excel`, { responseType: 'blob' });
  }
}
