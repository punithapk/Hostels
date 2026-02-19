import dayjs from 'dayjs';
import { ITenant } from 'app/shared/model/tenant.model';
import { IStudent } from 'app/shared/model/student.model';
import { PaymentMethod } from 'app/shared/model/enumerations/payment-method.model';

export interface IPayment {
  id?: string;
  amount?: number;
  paymentDate?: dayjs.Dayjs;
  paymentMethod?: keyof typeof PaymentMethod;
  remarks?: string | null;
  tenant?: ITenant;
  student?: IStudent;
}

export const defaultValue: Readonly<IPayment> = {};
