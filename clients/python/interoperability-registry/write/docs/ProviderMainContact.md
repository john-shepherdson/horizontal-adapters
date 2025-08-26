# ProviderMainContact


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**first_name** | **str** |  | 
**last_name** | **str** |  | [optional] 
**email** | **str** |  | 
**phone** | **str** |  | [optional] 
**position** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.provider_main_contact import ProviderMainContact

# TODO update the JSON string below
json = "{}"
# create an instance of ProviderMainContact from a JSON string
provider_main_contact_instance = ProviderMainContact.from_json(json)
# print the JSON string representation of the object
print(ProviderMainContact.to_json())

# convert the object into a dict
provider_main_contact_dict = provider_main_contact_instance.to_dict()
# create an instance of ProviderMainContact from a dict
provider_main_contact_from_dict = ProviderMainContact.from_dict(provider_main_contact_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


