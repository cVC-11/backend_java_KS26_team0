const Joi = require('joi');

/**
 * Validation schemas for Person API
 */

const PersonBase = Joi.object({
  first_name: Joi.string().optional(),
  last_name: Joi.string().optional(),
  birthday: Joi.string().optional(),
  town: Joi.string().optional(),
  country: Joi.string().optional(),
  married: Joi.string().optional(),
});

/**
 * Schema for creating a new person
 * Requires an id field
 */
const PersonCreate = PersonBase.keys({
  id: Joi.number().integer().required(),
});

/**
 * Schema for updating a person
 * All fields are optional
 */
const PersonUpdate = Joi.object({
  first_name: Joi.string().optional(),
  last_name: Joi.string().optional(),
  birthday: Joi.string().optional(),
  town: Joi.string().optional(),
  country: Joi.string().optional(),
  married: Joi.string().optional(),
});

/**
 * Schema for person response
 * Includes the id field
 */
const PersonResponse = PersonBase.keys({
  id: Joi.number().integer().required(),
});

module.exports = {
  PersonCreate,
  PersonUpdate,
  PersonResponse,
  PersonBase,
};
