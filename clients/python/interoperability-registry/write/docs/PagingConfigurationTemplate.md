# PagingConfigurationTemplate


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ConfigurationTemplate]**](ConfigurationTemplate.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_configuration_template import PagingConfigurationTemplate

# TODO update the JSON string below
json = "{}"
# create an instance of PagingConfigurationTemplate from a JSON string
paging_configuration_template_instance = PagingConfigurationTemplate.from_json(json)
# print the JSON string representation of the object
print(PagingConfigurationTemplate.to_json())

# convert the object into a dict
paging_configuration_template_dict = paging_configuration_template_instance.to_dict()
# create an instance of PagingConfigurationTemplate from a dict
paging_configuration_template_from_dict = PagingConfigurationTemplate.from_dict(paging_configuration_template_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


