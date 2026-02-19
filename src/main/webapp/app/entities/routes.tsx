import React from 'react';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Attendance from './attendance';
import Complaint from './complaint';
import Payment from './payment';
import Room from './room';
import Student from './student';
import Tenant from './tenant';
import Visitor from './visitor';
import { Route } from 'react-router';
/* jhipster-needle-add-route-import - JHipster will add routes here */

export default () => {
  return (
    <div>
      <ErrorBoundaryRoutes>
        {/* prettier-ignore */}
        <Route path="attendance/*" element={<Attendance />} />
        <Route path="complaint/*" element={<Complaint />} />
        <Route path="payment/*" element={<Payment />} />
        <Route path="room/*" element={<Room />} />
        <Route path="student/*" element={<Student />} />
        <Route path="tenant/*" element={<Tenant />} />
        <Route path="visitor/*" element={<Visitor />} />
        {/* jhipster-needle-add-route-path - JHipster will add routes here */}
      </ErrorBoundaryRoutes>
    </div>
  );
};
