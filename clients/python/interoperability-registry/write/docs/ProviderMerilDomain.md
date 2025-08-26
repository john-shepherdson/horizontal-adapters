# ProviderMerilDomain


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**meril_scientific_domain** | **str** |  | [optional] 
**meril_scientific_subdomain** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.provider_meril_domain import ProviderMerilDomain

# TODO update the JSON string below
json = "{}"
# create an instance of ProviderMerilDomain from a JSON string
provider_meril_domain_instance = ProviderMerilDomain.from_json(json)
# print the JSON string representation of the object
print(ProviderMerilDomain.to_json())

# convert the object into a dict
provider_meril_domain_dict = provider_meril_domain_instance.to_dict()
# create an instance of ProviderMerilDomain from a dict
provider_meril_domain_from_dict = ProviderMerilDomain.from_dict(provider_meril_domain_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


