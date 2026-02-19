import dayjs from 'dayjs';
import { ITenant } from 'app/shared/model/tenant.model';
import { IRoom } from 'app/shared/model/room.model';
import { FoodType } from 'app/shared/model/enumerations/food-type.model';
import { FoodStatus } from 'app/shared/model/enumerations/food-status.model';
import { EducationType } from 'app/shared/model/enumerations/education-type.model';

export interface IStudent {
  id?: string;
  studentName?: string;
  lastName?: string;
  mailId?: string;
  phoneNumber?: string;
  admissionDate?: dayjs.Dayjs;
  foodType?: keyof typeof FoodType;
  foodStatus?: keyof typeof FoodStatus;
  educationType?: keyof typeof EducationType;
  active?: boolean;
  tenant?: ITenant;
  room?: IRoom | null;
}

export const defaultValue: Readonly<IStudent> = {
  active: false,
};
