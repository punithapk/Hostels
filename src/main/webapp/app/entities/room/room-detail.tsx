import React, { useEffect } from 'react';
import { Link, useParams } from 'react-router-dom';
import { Button, Col, Row } from 'reactstrap';
import { Translate } from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntity } from './room.reducer';

export const RoomDetail = () => {
  const dispatch = useAppDispatch();

  const { id } = useParams<'id'>();

  useEffect(() => {
    dispatch(getEntity(id));
  }, []);

  const roomEntity = useAppSelector(state => state.room.entity);
  return (
    <Row>
      <Col md="8">
        <h2 data-cy="roomDetailsHeading">
          <Translate contentKey="hostelsApp.room.detail.title">Room</Translate>
        </h2>
        <dl className="jh-entity-details">
          <dt>
            <span id="id">
              <Translate contentKey="global.field.id">ID</Translate>
            </span>
          </dt>
          <dd>{roomEntity.id}</dd>
          <dt>
            <span id="roomNumber">
              <Translate contentKey="hostelsApp.room.roomNumber">Room Number</Translate>
            </span>
          </dt>
          <dd>{roomEntity.roomNumber}</dd>
          <dt>
            <span id="capacity">
              <Translate contentKey="hostelsApp.room.capacity">Capacity</Translate>
            </span>
          </dt>
          <dd>{roomEntity.capacity}</dd>
          <dt>
            <span id="occupied">
              <Translate contentKey="hostelsApp.room.occupied">Occupied</Translate>
            </span>
          </dt>
          <dd>{roomEntity.occupied}</dd>
          <dt>
            <span id="floor">
              <Translate contentKey="hostelsApp.room.floor">Floor</Translate>
            </span>
          </dt>
          <dd>{roomEntity.floor}</dd>
          <dt>
            <Translate contentKey="hostelsApp.room.tenant">Tenant</Translate>
          </dt>
          <dd>{roomEntity.tenant ? roomEntity.tenant.id : ''}</dd>
        </dl>
        <Button tag={Link} to="/room" replace color="info" data-cy="entityDetailsBackButton">
          <FontAwesomeIcon icon="arrow-left" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.back">Back</Translate>
          </span>
        </Button>
        &nbsp;
        <Button tag={Link} to={`/room/${roomEntity.id}/edit`} replace color="primary">
          <FontAwesomeIcon icon="pencil-alt" />{' '}
          <span className="d-none d-md-inline">
            <Translate contentKey="entity.action.edit">Edit</Translate>
          </span>
        </Button>
      </Col>
    </Row>
  );
};

export default RoomDetail;
