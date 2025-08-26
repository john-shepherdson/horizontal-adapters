# ConfigurationTemplateInstance


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**resource_id** | **str** |  | 
**configuration_template_id** | **str** |  | 
**catalogue_id** | **str** |  | 
**node** | **str** |  | [optional] 
**payload** | **Dict[str, object]** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.configuration_template_instance import ConfigurationTemplateInstance

# TODO update the JSON string below
json = "{}"
# create an instance of ConfigurationTemplateInstance from a JSON string
configuration_template_instance_instance = ConfigurationTemplateInstance.from_json(json)
# print the JSON string representation of the object
print(ConfigurationTemplateInstance.to_json())

# convert the object into a dict
configuration_template_instance_dict = configuration_template_instance_instance.to_dict()
# create an instance of ConfigurationTemplateInstance from a dict
configuration_template_instance_from_dict = ConfigurationTemplateInstance.from_dict(configuration_template_instance_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


