import React, { useEffect } from 'react';
import { Link, useParams } from 'react-router-dom';
import { Button, Col, Row } from 'reactstrap';
import { TextFormat, Translate } from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { APP_LOCAL_DATE_FORMAT } from 'app/config/constants';
import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './visitor.reducer';

export const VisitorDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const visitorEntity = useAppSelector(state => state.visitor.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="visitorDetailsHeading">
          <Translate contentKey="hostelsApp.visitor.detail.title">Visitor</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{visitorEntity.id}</dd>
          <dt>
            <span id="visitorName">
              <Translate contentKey="hostelsApp.visitor.visitorName">Visitor Name</Translate>
            </span>
          </dt>
          <dd>{visitorEntity.visitorName}</dd>
          <dt>
            <span id="visitDate">
              <Translate contentKey="hostelsApp.visitor.visitDate">Visit Date</Translate>
            </span>
          </dt>
          <dd>
            {visitorEntity.visitDate ? <TextFormat value={visitorEntity.visitDate} type="date" format={APP_LOCAL_DATE_FORMAT} /> : null}
          </dd>
          <dt>
            <Translate contentKey="hostelsApp.visitor.tenant">Tenant</Translate>
          </dt>
          <dd>{visitorEntity.tenant ? visitorEntity.tenant.id : ''}</dd>
          <dt>
            <Translate contentKey="hostelsApp.visitor.student">Student</Translate>
          </dt>
          <dd>{visitorEntity.student ? visitorEntity.student.id : ''}</dd>
        </dl>
        <Button tag={Link} to="/visitor" replace color="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button tag={Link} to={`/visitor/${visitorEntity.id}/edit`} replace color="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default VisitorDetail;
