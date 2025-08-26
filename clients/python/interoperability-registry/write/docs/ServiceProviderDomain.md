# ServiceProviderDomain


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**scientific_domain** | **str** |  | 
**scientific_subdomain** | **str** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.service_provider_domain import ServiceProviderDomain

# TODO update the JSON string below
json = "{}"
# create an instance of ServiceProviderDomain from a JSON string
service_provider_domain_instance = ServiceProviderDomain.from_json(json)
# print the JSON string representation of the object
print(ServiceProviderDomain.to_json())

# convert the object into a dict
service_provider_domain_dict = service_provider_domain_instance.to_dict()
# create an instance of ServiceProviderDomain from a dict
service_provider_domain_from_dict = ServiceProviderDomain.from_dict(service_provider_domain_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


