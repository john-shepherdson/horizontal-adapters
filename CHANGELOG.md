# Changelog

All notable changes to this project will be documented in this file.

### Known Issues
- Service's `mainContact` and `securityEmail` fields will return **null** if the User lacks the required authentication.
  Pydantic used in the Python client performs runtime validation and expects the data to conform exactly to the type 
  hints in the model. If the API returns null for fields that the model expects to be a non-null object or string, 
  Pydantic raises a validation error.
