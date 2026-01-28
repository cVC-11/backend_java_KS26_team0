from pydantic import BaseModel
from typing import Optional


class PersonBase(BaseModel):
    first_name: Optional[str] = None
    last_name: Optional[str] = None
    birthday: Optional[str] = None
    town: Optional[str] = None
    country: Optional[str] = None
    married: Optional[str] = None


class PersonCreate(PersonBase):
    id: int


class PersonUpdate(PersonBase):
    pass


class PersonResponse(PersonBase):
    id: int

    class Config:
        from_attributes = True

