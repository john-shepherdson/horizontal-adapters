# ConfigurationTemplate


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**interoperability_record_id** | **str** |  | 
**name** | **str** |  | 
**catalogue_id** | **str** |  | 
**node** | **str** |  | [optional] 
**description** | **str** |  | 
**form_model** | **Dict[str, object]** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.configuration_template import ConfigurationTemplate

# TODO update the JSON string below
json = "{}"
# create an instance of ConfigurationTemplate from a JSON string
configuration_template_instance = ConfigurationTemplate.from_json(json)
# print the JSON string representation of the object
print(ConfigurationTemplate.to_json())

# convert the object into a dict
configuration_template_dict = configuration_template_instance.to_dict()
# create an instance of ConfigurationTemplate from a dict
configuration_template_from_dict = ConfigurationTemplate.from_dict(configuration_template_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


