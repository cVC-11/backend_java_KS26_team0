const express = require('express');
const router = express.Router();
const Person = require('../models');
const schemas = require('../schemas');

/**
 * @swagger
 * /api/people:
 *   get:
 *     summary: Get all people
 *     description: Retrieves a list of all people from the database
 *     tags:
 *       - People
 *     responses:
 *       200:
 *         description: A list of people
 *         content:
 *           application/json:
 *             schema:
 *               type: array
 *               items:
 *                 $ref: '#/components/schemas/Person'
 *       500:
 *         description: Server error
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
 * @swagger
 * /api/people/{person_id}:
 *   get:
 *     summary: Get a person by ID
 *     description: Retrieves a specific person by their ID
 *     tags:
 *       - People
 *     parameters:
 *       - in: path
 *         name: person_id
 *         schema:
 *           type: integer
 *         required: true
 *         description: The person ID
 *     responses:
 *       200:
 *         description: A person object
 *         content:
 *           application/json:
 *             schema:
 *               $ref: '#/components/schemas/Person'
 *       404:
 *         description: Person not found
 *       500:
 *         description: Server error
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
 * @swagger
 * /api/people:
 *   post:
 *     summary: Create a new person
 *     description: Creates a new person in the database. 
 *     tags:
 *       - People
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             $ref: '#/components/schemas/PersonCreate'
 *     responses:
 *       201:
 *         description: Person created successfully
 *         content:
 *           application/json:
 *             schema:
 *               $ref: '#/components/schemas/Person'
 *       400:
 *         description: Validation error
 *       409:
 *         description: Person with this ID already exists
 *       500:
 *         description: Server error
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
 * @swagger
 * /api/people/{person_id}:
 *   put:
 *     summary: Update a person
 *     description: Updates an existing person by ID. Only provided fields will be updated.
 *     tags:
 *       - People
 *     parameters:
 *       - in: path
 *         name: person_id
 *         schema:
 *           type: integer
 *         required: true
 *         description: The person ID
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             $ref: '#/components/schemas/PersonUpdate'
 *     responses:
 *       200:
 *         description: Person updated successfully
 *         content:
 *           application/json:
 *             schema:
 *               $ref: '#/components/schemas/Person'
 *       400:
 *         description: Validation error
 *       404:
 *         description: Person not found
 *       500:
 *         description: Server error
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
 * @swagger
 * /api/people/{person_id}:
 *   delete:
 *     summary: Delete a person
 *     description: Deletes a person by ID
 *     tags:
 *       - People
 *     parameters:
 *       - in: path
 *         name: person_id
 *         schema:
 *           type: integer
 *         required: true
 *         description: The person ID
 *     responses:
 *       204:
 *         description: Person deleted successfully
 *       404:
 *         description: Person not found
 *       500:
 *         description: Server error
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
