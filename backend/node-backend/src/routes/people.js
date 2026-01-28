const express = require('express');
const router = express.Router();
const Person = require('../models');
const schemas = require('../schemas');

/**
 * GET /api/people
 * Get all people from the database
 */
router.get('/', async (req, res) => {
  try {
    const people = await Person.findAll();
    res.json(people);
  } catch (error) {
    console.error('Error fetching people:', error);
    res.status(500).json({ error: 'Failed to fetch people' });
  }
});

/**
 * GET /api/people/:person_id
 * Get a person by ID
 */
router.get('/:person_id', async (req, res) => {
  try {
    const { person_id } = req.params;
    const person = await Person.findById(parseInt(person_id));
    
    if (!person) {
      return res.status(404).json({
        error: `Person with id ${person_id} not found`,
      });
    }
    
    res.json(person);
  } catch (error) {
    console.error('Error fetching person:', error);
    res.status(500).json({ error: 'Failed to fetch person' });
  }
});

/**
 * POST /api/people
 * Create a new person
 */
router.post('/', async (req, res) => {
  try {
    // Validate request body
    const { error, value } = schemas.PersonCreate.validate(req.body);
    if (error) {
      return res.status(400).json({
        error: `Validation error: ${error.details[0].message}`,
      });
    }

    // Check if person with this ID already exists
    const exists = await Person.exists(value.id);
    if (exists) {
      return res.status(409).json({
        error: `Person with id ${value.id} already exists`,
      });
    }

    // Create the person
    const person = await Person.create(value);
    res.status(201).json(person);
  } catch (error) {
    console.error('Error creating person:', error);
    res.status(500).json({ error: 'Failed to create person' });
  }
});

/**
 * PUT /api/people/:person_id
 * Update an existing person
 */
router.put('/:person_id', async (req, res) => {
  try {
    const { person_id } = req.params;

    // Validate request body
    const { error, value } = schemas.PersonUpdate.validate(req.body);
    if (error) {
      return res.status(400).json({
        error: `Validation error: ${error.details[0].message}`,
      });
    }

    // Check if person exists
    const person = await Person.findById(parseInt(person_id));
    if (!person) {
      return res.status(404).json({
        error: `Person with id ${person_id} not found`,
      });
    }

    // Update the person
    const updatedPerson = await Person.update(parseInt(person_id), value);
    res.json(updatedPerson);
  } catch (error) {
    console.error('Error updating person:', error);
    res.status(500).json({ error: 'Failed to update person' });
  }
});

/**
 * DELETE /api/people/:person_id
 * Delete a person by ID
 */
router.delete('/:person_id', async (req, res) => {
  try {
    const { person_id } = req.params;

    // Check if person exists
    const person = await Person.findById(parseInt(person_id));
    if (!person) {
      return res.status(404).json({
        error: `Person with id ${person_id} not found`,
      });
    }

    // Delete the person
    await Person.delete(parseInt(person_id));
    res.status(204).send();
  } catch (error) {
    console.error('Error deleting person:', error);
    res.status(500).json({ error: 'Failed to delete person' });
  }
});

module.exports = router;
