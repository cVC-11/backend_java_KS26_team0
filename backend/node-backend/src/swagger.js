const swaggerJsdoc = require('swagger-jsdoc');
const joiToSwagger = require('joi-to-swagger');
const schemas = require('./schemas');

// Convert Joi schemas to Swagger format
const personResponseSwagger = joiToSwagger(schemas.PersonResponse);
const personCreateSwagger = joiToSwagger(schemas.PersonCreate);
const personUpdateSwagger = joiToSwagger(schemas.PersonUpdate);

const options = {
  definition: {
    openapi: '3.0.0',
    info: {
      title: 'People API',
      description: 'CRUD operations for People API built with Express.js',
      version: '1.0.0',
      contact: {
        name: 'API Support',
      },
    },
    servers: [
      {
        url: 'http://localhost:3000',
        description: 'Development server',
      },
    ],
    components: {
      schemas: {
        Person: personResponseSwagger.swagger,
        PersonCreate: personCreateSwagger.swagger,
        PersonUpdate: personUpdateSwagger.swagger,
      },
    },
  },
  apis: ['./src/routes/*.js'],
};

module.exports = swaggerJsdoc(options);
