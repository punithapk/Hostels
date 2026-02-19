import dayjs from 'dayjs';
import { ITenant } from 'app/shared/model/tenant.model';
import { IStudent } from 'app/shared/model/student.model';

export interface IComplaint {
  id?: string;
  title?: string;
  description?: string;
  status?: string;
  createdDate?: dayjs.Dayjs;
  tenant?: ITenant;
  student?: IStudent;
}

export const defaultValue: Readonly<IComplaint> = {};
