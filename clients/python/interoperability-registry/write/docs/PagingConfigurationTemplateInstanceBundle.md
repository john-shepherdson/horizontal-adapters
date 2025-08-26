# PagingConfigurationTemplateInstanceBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ConfigurationTemplateInstanceBundle]**](ConfigurationTemplateInstanceBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_configuration_template_instance_bundle import PagingConfigurationTemplateInstanceBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingConfigurationTemplateInstanceBundle from a JSON string
paging_configuration_template_instance_bundle_instance = PagingConfigurationTemplateInstanceBundle.from_json(json)
# print the JSON string representation of the object
print(PagingConfigurationTemplateInstanceBundle.to_json())

# convert the object into a dict
paging_configuration_template_instance_bundle_dict = paging_configuration_template_instance_bundle_instance.to_dict()
# create an instance of PagingConfigurationTemplateInstanceBundle from a dict
paging_configuration_template_instance_bundle_from_dict = PagingConfigurationTemplateInstanceBundle.from_dict(paging_configuration_template_instance_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


