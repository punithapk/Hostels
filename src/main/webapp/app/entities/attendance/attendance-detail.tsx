import React, { useEffect } from 'react';
import { Link, useParams } from 'react-router-dom';
import { Button, Col, Row } from 'reactstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './attendance.reducer';

export const AttendanceDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const attendanceEntity = useAppSelector(state => state.attendance.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="attendanceDetailsHeading">
          <Translate contentKey="hostelsApp.attendance.detail.title">Attendance</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{attendanceEntity.id}</dd>
          <dt>
            <span id="date">
              <Translate contentKey="hostelsApp.attendance.date">Date</Translate>
            </span>
          </dt>
          <dd>{attendanceEntity.date ? <TextFormat value={attendanceEntity.date} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}</dd>
          <dt>
            <span id="present">
              <Translate contentKey="hostelsApp.attendance.present">Present</Translate>
            </span>
          </dt>
          <dd>{attendanceEntity.present ? 'true' : 'false'}</dd>
          <dt>
            <Translate contentKey="hostelsApp.attendance.tenant">Tenant</Translate>
          </dt>
          <dd>{attendanceEntity.tenant ? attendanceEntity.tenant.id : ''}</dd>
          <dt>
            <Translate contentKey="hostelsApp.attendance.student">Student</Translate>
          </dt>
          <dd>{attendanceEntity.student ? attendanceEntity.student.id : ''}</dd>
        </dl>
        <Button tag={Link} to="/attendance" replace color="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button tag={Link} to={`/attendance/${attendanceEntity.id}/edit`} replace color="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default AttendanceDetail;
