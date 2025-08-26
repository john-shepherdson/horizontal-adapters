# ResourceTypeInfo


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**resource_type** | **str** |  | 
**resource_type_general** | **str** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.resource_type_info import ResourceTypeInfo

# TODO update the JSON string below
json = "{}"
# create an instance of ResourceTypeInfo from a JSON string
resource_type_info_instance = ResourceTypeInfo.from_json(json)
# print the JSON string representation of the object
print(ResourceTypeInfo.to_json())

# convert the object into a dict
resource_type_info_dict = resource_type_info_instance.to_dict()
# create an instance of ResourceTypeInfo from a dict
resource_type_info_from_dict = ResourceTypeInfo.from_dict(resource_type_info_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


