import React, { useEffect } from 'react';
import { Link, useParams } from 'react-router-dom';
import { Button, Col, Row } from 'reactstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './student.reducer';

export const StudentDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const studentEntity = useAppSelector(state => state.student.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="studentDetailsHeading">
          <Translate contentKey="hostelsApp.student.detail.title">Student</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{studentEntity.id}</dd>
          <dt>
            <span id="studentName">
              <Translate contentKey="hostelsApp.student.studentName">Student Name</Translate>
            </span>
          </dt>
          <dd>{studentEntity.studentName}</dd>
          <dt>
            <span id="lastName">
              <Translate contentKey="hostelsApp.student.lastName">Last Name</Translate>
            </span>
          </dt>
          <dd>{studentEntity.lastName}</dd>
          <dt>
            <span id="mailId">
              <Translate contentKey="hostelsApp.student.mailId">Mail Id</Translate>
            </span>
          </dt>
          <dd>{studentEntity.mailId}</dd>
          <dt>
            <span id="phoneNumber">
              <Translate contentKey="hostelsApp.student.phoneNumber">Phone Number</Translate>
            </span>
          </dt>
          <dd>{studentEntity.phoneNumber}</dd>
          <dt>
            <span id="admissionDate">
              <Translate contentKey="hostelsApp.student.admissionDate">Admission Date</Translate>
            </span>
          </dt>
          <dd>
            {studentEntity.admissionDate ? (
              <TextFormat value={studentEntity.admissionDate} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <span id="foodType">
              <Translate contentKey="hostelsApp.student.foodType">Food Type</Translate>
            </span>
          </dt>
          <dd>{studentEntity.foodType}</dd>
          <dt>
            <span id="foodStatus">
              <Translate contentKey="hostelsApp.student.foodStatus">Food Status</Translate>
            </span>
          </dt>
          <dd>{studentEntity.foodStatus}</dd>
          <dt>
            <span id="educationType">
              <Translate contentKey="hostelsApp.student.educationType">Education Type</Translate>
            </span>
          </dt>
          <dd>{studentEntity.educationType}</dd>
          <dt>
            <span id="active">
              <Translate contentKey="hostelsApp.student.active">Active</Translate>
            </span>
          </dt>
          <dd>{studentEntity.active ? 'true' : 'false'}</dd>
          <dt>
            <Translate contentKey="hostelsApp.student.tenant">Tenant</Translate>
          </dt>
          <dd>{studentEntity.tenant ? studentEntity.tenant.id : ''}</dd>
          <dt>
            <Translate contentKey="hostelsApp.student.room">Room</Translate>
          </dt>
          <dd>{studentEntity.room ? studentEntity.room.id : ''}</dd>
        </dl>
        <Button tag={Link} to="/student" replace color="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button tag={Link} to={`/student/${studentEntity.id}/edit`} replace color="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default StudentDetail;
