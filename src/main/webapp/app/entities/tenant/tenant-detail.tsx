import React, { useEffect } from 'react';
import { Link, useParams } from 'react-router-dom';
import { Button, Col, Row } from 'reactstrap';
import { Translate } from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './tenant.reducer';

export const TenantDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const tenantEntity = useAppSelector(state => state.tenant.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="tenantDetailsHeading">
          <Translate contentKey="hostelsApp.tenant.detail.title">Tenant</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.id}</dd>
          <dt>
            <span id="hostelName">
              <Translate contentKey="hostelsApp.tenant.hostelName">Hostel Name</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.hostelName}</dd>
          <dt>
            <span id="ownerName">
              <Translate contentKey="hostelsApp.tenant.ownerName">Owner Name</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.ownerName}</dd>
          <dt>
            <span id="contactEmail">
              <Translate contentKey="hostelsApp.tenant.contactEmail">Contact Email</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.contactEmail}</dd>
          <dt>
            <span id="contactPhone">
              <Translate contentKey="hostelsApp.tenant.contactPhone">Contact Phone</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.contactPhone}</dd>
          <dt>
            <span id="address">
              <Translate contentKey="hostelsApp.tenant.address">Address</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.address}</dd>
          <dt>
            <span id="subscriptionPlan">
              <Translate contentKey="hostelsApp.tenant.subscriptionPlan">Subscription Plan</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.subscriptionPlan}</dd>
          <dt>
            <span id="active">
              <Translate contentKey="hostelsApp.tenant.active">Active</Translate>
            </span>
          </dt>
          <dd>{tenantEntity.active ? 'true' : 'false'}</dd>
        </dl>
        <Button tag={Link} to="/tenant" replace color="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button tag={Link} to={`/tenant/${tenantEntity.id}/edit`} replace color="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default TenantDetail;
