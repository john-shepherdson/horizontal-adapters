# ServiceMainContact


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**first_name** | **str** |  | 
**last_name** | **str** |  | 
**email** | **str** |  | 
**phone** | **str** |  | [optional] 
**position** | **str** |  | [optional] 
**organisation** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.service_main_contact import ServiceMainContact

# TODO update the JSON string below
json = "{}"
# create an instance of ServiceMainContact from a JSON string
service_main_contact_instance = ServiceMainContact.from_json(json)
# print the JSON string representation of the object
print(ServiceMainContact.to_json())

# convert the object into a dict
service_main_contact_dict = service_main_contact_instance.to_dict()
# create an instance of ServiceMainContact from a dict
service_main_contact_from_dict = ServiceMainContact.from_dict(service_main_contact_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


