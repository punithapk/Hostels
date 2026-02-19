import React, { useEffect } from 'react';
import { Link, useParams } from 'react-router-dom';
import { Button, Col, Row } from 'reactstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './complaint.reducer';

export const ComplaintDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const complaintEntity = useAppSelector(state => state.complaint.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="complaintDetailsHeading">
          <Translate contentKey="hostelsApp.complaint.detail.title">Complaint</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{complaintEntity.id}</dd>
          <dt>
            <span id="title">
              <Translate contentKey="hostelsApp.complaint.title">Title</Translate>
            </span>
          </dt>
          <dd>{complaintEntity.title}</dd>
          <dt>
            <span id="description">
              <Translate contentKey="hostelsApp.complaint.description">Description</Translate>
            </span>
          </dt>
          <dd>{complaintEntity.description}</dd>
          <dt>
            <span id="status">
              <Translate contentKey="hostelsApp.complaint.status">Status</Translate>
            </span>
          </dt>
          <dd>{complaintEntity.status}</dd>
          <dt>
            <span id="createdDate">
              <Translate contentKey="hostelsApp.complaint.createdDate">Created Date</Translate>
            </span>
          </dt>
          <dd>
            {complaintEntity.createdDate ? (
              <TextFormat value={complaintEntity.createdDate} type="date" format={APP_LOCAL_DATE_FORMAT} />
            ) : null}
          </dd>
          <dt>
            <Translate contentKey="hostelsApp.complaint.tenant">Tenant</Translate>
          </dt>
          <dd>{complaintEntity.tenant ? complaintEntity.tenant.id : ''}</dd>
          <dt>
            <Translate contentKey="hostelsApp.complaint.student">Student</Translate>
          </dt>
          <dd>{complaintEntity.student ? complaintEntity.student.id : ''}</dd>
        </dl>
        <Button tag={Link} to="/complaint" replace color="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button tag={Link} to={`/complaint/${complaintEntity.id}/edit`} replace color="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default ComplaintDetail;
