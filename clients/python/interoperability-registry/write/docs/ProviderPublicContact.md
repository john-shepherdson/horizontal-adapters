# ProviderPublicContact


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**first_name** | **str** |  | [optional] 
**last_name** | **str** |  | [optional] 
**email** | **str** |  | 
**phone** | **str** |  | [optional] 
**position** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.provider_public_contact import ProviderPublicContact

# TODO update the JSON string below
json = "{}"
# create an instance of ProviderPublicContact from a JSON string
provider_public_contact_instance = ProviderPublicContact.from_json(json)
# print the JSON string representation of the object
print(ProviderPublicContact.to_json())

# convert the object into a dict
provider_public_contact_dict = provider_public_contact_instance.to_dict()
# create an instance of ProviderPublicContact from a dict
provider_public_contact_from_dict = ProviderPublicContact.from_dict(provider_public_contact_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


