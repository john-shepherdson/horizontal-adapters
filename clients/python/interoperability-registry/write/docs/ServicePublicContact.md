# ServicePublicContact


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**first_name** | **str** |  | [optional] 
**last_name** | **str** |  | [optional] 
**email** | **str** |  | [optional] 
**phone** | **str** |  | [optional] 
**position** | **str** |  | [optional] 
**organisation** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.service_public_contact import ServicePublicContact

# TODO update the JSON string below
json = "{}"
# create an instance of ServicePublicContact from a JSON string
service_public_contact_instance = ServicePublicContact.from_json(json)
# print the JSON string representation of the object
print(ServicePublicContact.to_json())

# convert the object into a dict
service_public_contact_dict = service_public_contact_instance.to_dict()
# create an instance of ServicePublicContact from a dict
service_public_contact_from_dict = ServicePublicContact.from_dict(service_public_contact_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


