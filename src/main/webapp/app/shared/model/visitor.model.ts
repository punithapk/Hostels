import dayjs from 'dayjs';
import { ITenant } from 'app/shared/model/tenant.model';
import { IStudent } from 'app/shared/model/student.model';

export interface IVisitor {
  id?: string;
  visitorName?: string;
  visitDate?: dayjs.Dayjs;
  tenant?: ITenant;
  student?: IStudent;
}

export const defaultValue: Readonly<IVisitor> = {};
