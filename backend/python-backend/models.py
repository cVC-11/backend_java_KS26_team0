from sqlalchemy import Column, Integer, String
from database import Base


class Person(Base):
    __tablename__ = "people"

    id = Column(Integer, primary_key=True, index=True)
    first_name = Column(String, nullable=True)
    last_name = Column(String, nullable=True)
    birthday = Column(String, nullable=True)
    town = Column(String, nullable=True)
    country = Column(String, nullable=True)
    married = Column(String, nullable=True)

