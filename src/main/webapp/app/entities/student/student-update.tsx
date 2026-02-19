import React, { useEffect } from 'react';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { Button, Col, FormText, Row } from 'reactstrap';
import { Translate, ValidatedField, ValidatedForm, translate } from 'react-jhipster';
import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';

import { useAppDispatch, useAppSelector } from 'app/config/store';

import { getEntities as getTenants } from 'app/entities/tenant/tenant.reducer';
import { getEntities as getRooms } from 'app/entities/room/room.reducer';
import { FoodType } from 'app/shared/model/enumerations/food-type.model';
import { FoodStatus } from 'app/shared/model/enumerations/food-status.model';
import { EducationType } from 'app/shared/model/enumerations/education-type.model';
import { createEntity, getEntity, reset, updateEntity } from './student.reducer';

export const StudentUpdate = () => {
  const dispatch = useAppDispatch();

  const navigate = useNavigate();

  const { id } = useParams<'id'>();
  const isNew = id === undefined;

  const tenants = useAppSelector(state => state.tenant.entities);
  const rooms = useAppSelector(state => state.room.entities);
  const studentEntity = useAppSelector(state => state.student.entity);
  const loading = useAppSelector(state => state.student.loading);
  const updating = useAppSelector(state => state.student.updating);
  const updateSuccess = useAppSelector(state => state.student.updateSuccess);
  const foodTypeValues = Object.keys(FoodType);
  const foodStatusValues = Object.keys(FoodStatus);
  const educationTypeValues = Object.keys(EducationType);

  const handleClose = () => {
    navigate(`/student${location.search}`);
  };

  useEffect(() => {
    if (isNew) {
      dispatch(reset());
    } else {
      dispatch(getEntity(id));
    }

    dispatch(getTenants({}));
    dispatch(getRooms({}));
  }, []);

  useEffect(() => {
    if (updateSuccess) {
      handleClose();
    }
  }, [updateSuccess]);

  const saveEntity = values => {
    const entity = {
      ...studentEntity,
      ...values,
      tenant: tenants.find(it => it.id.toString() === values.tenant?.toString()),
      room: rooms.find(it => it.id.toString() === values.room?.toString()),
    };

    if (isNew) {
      dispatch(createEntity(entity));
    } else {
      dispatch(updateEntity(entity));
    }
  };

  const defaultValues = () =>
    isNew
      ? {}
      : {
          foodType: 'VEG',
          foodStatus: 'WITH_FOOD',
          educationType: 'STUDENT',
          ...studentEntity,
          tenant: studentEntity?.tenant?.id,
          room: studentEntity?.room?.id,
        };

  return (
    <div>
      <Row className="justify-content-center">
        <Col md="8">
          <h2 id="hostelsApp.student.home.createOrEditLabel" data-cy="StudentCreateUpdateHeading">
            <Translate contentKey="hostelsApp.student.home.createOrEditLabel">Create or edit a Student</Translate>
          </h2>
        </Col>
      </Row>
      <Row className="justify-content-center">
        <Col md="8">
          {loading ? (
            <p>Loading...</p>
          ) : (
            <ValidatedForm defaultValues={defaultValues()} onSubmit={saveEntity}>
              {!isNew ? (
                <ValidatedField
                  name="id"
                  required
                  readOnly
                  id="student-id"
                  label={translate('global.field.id')}
                  validate={{ required: true }}
                />
              ) : null}
              <ValidatedField
                label={translate('hostelsApp.student.studentName')}
                id="student-studentName"
                name="studentName"
                data-cy="studentName"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('hostelsApp.student.lastName')}
                id="student-lastName"
                name="lastName"
                data-cy="lastName"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('hostelsApp.student.mailId')}
                id="student-mailId"
                name="mailId"
                data-cy="mailId"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('hostelsApp.student.phoneNumber')}
                id="student-phoneNumber"
                name="phoneNumber"
                data-cy="phoneNumber"
                type="text"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('hostelsApp.student.admissionDate')}
                id="student-admissionDate"
                name="admissionDate"
                data-cy="admissionDate"
                type="date"
                validate={{
                  required: { value: true, message: translate('entity.validation.required') },
                }}
              />
              <ValidatedField
                label={translate('hostelsApp.student.foodType')}
                id="student-foodType"
                name="foodType"
                data-cy="foodType"
                type="select"
              >
                {foodTypeValues.map(foodType => (
                  <option value={foodType} key={foodType}>
                    {translate(`hostelsApp.FoodType.${foodType}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label={translate('hostelsApp.student.foodStatus')}
                id="student-foodStatus"
                name="foodStatus"
                data-cy="foodStatus"
                type="select"
              >
                {foodStatusValues.map(foodStatus => (
                  <option value={foodStatus} key={foodStatus}>
                    {translate(`hostelsApp.FoodStatus.${foodStatus}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label={translate('hostelsApp.student.educationType')}
                id="student-educationType"
                name="educationType"
                data-cy="educationType"
                type="select"
              >
                {educationTypeValues.map(educationType => (
                  <option value={educationType} key={educationType}>
                    {translate(`hostelsApp.EducationType.${educationType}`)}
                  </option>
                ))}
              </ValidatedField>
              <ValidatedField
                label={translate('hostelsApp.student.active')}
                id="student-active"
                name="active"
                data-cy="active"
                check
                type="checkbox"
              />
              <ValidatedField
                id="student-tenant"
                name="tenant"
                data-cy="tenant"
                label={translate('hostelsApp.student.tenant')}
                type="select"
                required
              >
                <option value="" key="0" />
                {tenants
                  ? tenants.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <FormText>
                <Translate contentKey="entity.validation.required">This field is required.</Translate>
              </FormText>
              <ValidatedField id="student-room" name="room" data-cy="room" label={translate('hostelsApp.student.room')} type="select">
                <option value="" key="0" />
                {rooms
                  ? rooms.map(otherEntity => (
                      <option value={otherEntity.id} key={otherEntity.id}>
                        {otherEntity.id}
                      </option>
                    ))
                  : null}
              </ValidatedField>
              <Button tag={Link} id="cancel-save" data-cy="entityCreateCancelButton" to="/student" replace color="info">
                <FontAwesomeIcon icon="arrow-left" />
                &nbsp;
                <span className="d-none d-md-inline">
                  <Translate contentKey="entity.action.back">Back</Translate>
                </span>
              </Button>
              &nbsp;
              <Button color="primary" id="save-entity" data-cy="entityCreateSaveButton" type="submit" disabled={updating}>
                <FontAwesomeIcon icon="save" />
                &nbsp;
                <Translate contentKey="entity.action.save">Save</Translate>
              </Button>
            </ValidatedForm>
          )}
        </Col>
      </Row>
    </div>
  );
};

export default StudentUpdate;
