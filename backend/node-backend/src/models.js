const pool = require('./db');

/**
 * Person Model
 * Represents a person entity in the database
 */

class Person {
  /**
   * Create a new person in the database
   */
  static async create(personData) {
    const { id, first_name, last_name, birthday, town, country, married } = personData;
    
    const query = `
      INSERT INTO people (id, first_name, last_name, birthday, town, country, married)
      VALUES ($1, $2, $3, $4, $5, $6, $7)
      RETURNING *
    `;
    
    const values = [id, first_name, last_name, birthday, town, country, married];
    const result = await pool.query(query, values);
    return result.rows[0];
  }

  /**
   * Get all people from the database
   */
  static async findAll() {
    const query = 'SELECT * FROM people';
    const result = await pool.query(query);
    return result.rows;
  }

  /**
   * Get a person by ID
   */
  static async findById(id) {
    const query = 'SELECT * FROM people WHERE id = $1';
    const result = await pool.query(query, [id]);
    return result.rows[0];
  }

  /**
   * Update a person by ID
   */
  static async update(id, updateData) {
    const allowedFields = ['first_name', 'last_name', 'birthday', 'town', 'country', 'married'];
    const fields = [];
    const values = [];
    let paramIndex = 1;

    for (const [key, value] of Object.entries(updateData)) {
      if (allowedFields.includes(key) && value !== undefined) {
        fields.push(`${key} = $${paramIndex}`);
        values.push(value);
        paramIndex++;
      }
    }

    if (fields.length === 0) {
      return this.findById(id);
    }

    values.push(id);
    const query = `
      UPDATE people
      SET ${fields.join(', ')}
      WHERE id = $${paramIndex}
      RETURNING *
    `;

    const result = await pool.query(query, values);
    return result.rows[0];
  }

  /**
   * Delete a person by ID
   */
  static async delete(id) {
    const query = 'DELETE FROM people WHERE id = $1 RETURNING *';
    const result = await pool.query(query, [id]);
    return result.rows[0];
  }

  /**
   * Check if a person with the given ID exists
   */
  static async exists(id) {
    const query = 'SELECT 1 FROM people WHERE id = $1';
    const result = await pool.query(query, [id]);
    return result.rows.length > 0;
  }
}

module.exports = Person;
