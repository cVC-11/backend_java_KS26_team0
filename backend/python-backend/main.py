from fastapi import FastAPI, Depends, HTTPException, status
from sqlalchemy.orm import Session
from typing import List
import models
import schemas
from database import get_db, engine

# Create database tables (if they don't exist)
models.Base.metadata.create_all(bind=engine)

app = FastAPI(
    title="People API",
    description="CRUD operations for People API built with FastAPI",
    version="1.0.0"
)


@app.get("/api/people", response_model=List[schemas.PersonResponse], tags=["People"])
def get_all_people(db: Session = Depends(get_db)):
    """Get all people from the database"""
    people = db.query(models.Person).all()
    return people


@app.get("/api/people/{person_id}", response_model=schemas.PersonResponse, tags=["People"])
def get_person(person_id: int, db: Session = Depends(get_db)):
    """Get a person by ID"""
    person = db.query(models.Person).filter(models.Person.id == person_id).first()
    if person is None:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND,
            detail=f"Person with id {person_id} not found"
        )
    return person


@app.post("/api/people", response_model=schemas.PersonResponse, status_code=status.HTTP_201_CREATED, tags=["People"])
def create_person(person: schemas.PersonCreate, db: Session = Depends(get_db)):
    """Create a new person"""
    # Check if person with this ID already exists
    existing_person = db.query(models.Person).filter(models.Person.id == person.id).first()
    if existing_person:
        raise HTTPException(
            status_code=status.HTTP_409_CONFLICT,
            detail=f"Person with id {person.id} already exists"
        )
    
    db_person = models.Person(
        id=person.id,
        first_name=person.first_name,
        last_name=person.last_name,
        birthday=person.birthday,
        town=person.town,
        country=person.country,
        married=person.married
    )
    db.add(db_person)
    db.commit()
    db.refresh(db_person)
    return db_person


@app.put("/api/people/{person_id}", response_model=schemas.PersonResponse, tags=["People"])
def update_person(person_id: int, person: schemas.PersonUpdate, db: Session = Depends(get_db)):
    """Update an existing person"""
    db_person = db.query(models.Person).filter(models.Person.id == person_id).first()
    if db_person is None:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND,
            detail=f"Person with id {person_id} not found"
        )
    
    # Update only provided fields
    update_data = person.model_dump(exclude_unset=True)
    for field, value in update_data.items():
        setattr(db_person, field, value)
    
    db.commit()
    db.refresh(db_person)
    return db_person


@app.delete("/api/people/{person_id}", status_code=status.HTTP_204_NO_CONTENT, tags=["People"])
def delete_person(person_id: int, db: Session = Depends(get_db)):
    """Delete a person by ID"""
    db_person = db.query(models.Person).filter(models.Person.id == person_id).first()
    if db_person is None:
        raise HTTPException(
            status_code=status.HTTP_404_NOT_FOUND,
            detail=f"Person with id {person_id} not found"
        )
    
    db.delete(db_person)
    db.commit()
    return None


@app.get("/", tags=["Root"])
def root():
    """Root endpoint"""
    return {
        "message": "People API",
        "docs": "/docs",
        "openapi": "/openapi.json"
    }

