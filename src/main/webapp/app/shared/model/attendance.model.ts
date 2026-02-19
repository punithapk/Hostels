import dayjs from 'dayjs';
import { ITenant } from 'app/shared/model/tenant.model';
import { IStudent } from 'app/shared/model/student.model';

export interface IAttendance {
  id?: string;
  date?: dayjs.Dayjs;
  present?: boolean;
  tenant?: ITenant;
  student?: IStudent;
}

export const defaultValue: Readonly<IAttendance> = {
  present: false,
};
