# PagingConfigurationTemplateInstance


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ConfigurationTemplateInstance]**](ConfigurationTemplateInstance.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_configuration_template_instance import PagingConfigurationTemplateInstance

# TODO update the JSON string below
json = "{}"
# create an instance of PagingConfigurationTemplateInstance from a JSON string
paging_configuration_template_instance_instance = PagingConfigurationTemplateInstance.from_json(json)
# print the JSON string representation of the object
print(PagingConfigurationTemplateInstance.to_json())

# convert the object into a dict
paging_configuration_template_instance_dict = paging_configuration_template_instance_instance.to_dict()
# create an instance of PagingConfigurationTemplateInstance from a dict
paging_configuration_template_instance_from_dict = PagingConfigurationTemplateInstance.from_dict(paging_configuration_template_instance_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


