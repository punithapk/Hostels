import React from 'react';
import { Route } from 'react-router-dom';

import ErrorBoundaryRoutes from 'app/shared/error/error-boundary-routes';

import Visitor from './visitor';
import VisitorDetail from './visitor-detail';
import VisitorUpdate from './visitor-update';
import VisitorDeleteDialog from './visitor-delete-dialog';

const VisitorRoutes = () => (
  <ErrorBoundaryRoutes>
    <Route index element={<Visitor />} />
    <Route path="new" element={<VisitorUpdate />} />
    <Route path=":id">
      <Route index element={<VisitorDetail />} />
      <Route path="edit" element={<VisitorUpdate />} />
      <Route path="delete" element={<VisitorDeleteDialog />} />
    </Route>
  </ErrorBoundaryRoutes>
);

export default VisitorRoutes;
