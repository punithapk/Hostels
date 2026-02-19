import attendance from 'app/entities/attendance/attendance.reducer';
import complaint from 'app/entities/complaint/complaint.reducer';
import payment from 'app/entities/payment/payment.reducer';
import room from 'app/entities/room/room.reducer';
import student from 'app/entities/student/student.reducer';
import tenant from 'app/entities/tenant/tenant.reducer';
import visitor from 'app/entities/visitor/visitor.reducer';
/* jhipster-needle-add-reducer-import - JHipster will add reducer here */

const entitiesReducers = {
  attendance,
  complaint,
  payment,
  room,
  student,
  tenant,
  visitor,
  /* jhipster-needle-add-reducer-combine - JHipster will add reducer here */
};

export default entitiesReducers;
