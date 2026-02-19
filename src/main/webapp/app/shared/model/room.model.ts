import { ITenant } from 'app/shared/model/tenant.model';

export interface IRoom {
  id?: string;
  roomNumber?: string;
  capacity?: number;
  occupied?: number | null;
  floor?: number | null;
  tenant?: ITenant;
}

export const defaultValue: Readonly<IRoom> = {};
