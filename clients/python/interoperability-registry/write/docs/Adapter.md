# Adapter


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**name** | **str** |  | 
**catalogue_id** | **str** |  | 
**node** | **str** |  | [optional] 
**description** | **str** |  | 
**linked_resource** | [**LinkedResource**](LinkedResource.md) |  | 
**tagline** | **str** |  | [optional] 
**logo** | **str** |  | [optional] 
**documentation** | **str** |  | 
**repository** | **str** |  | 
**releases** | **List[str]** |  | [optional] 
**programming_language** | **str** |  | 
**license** | **str** |  | 
**version** | **str** |  | 
**change_log** | **str** |  | 
**last_update** | **datetime** |  | 
**admins** | [**List[User]**](User.md) |  | 

## Example

```python
from interoperability_registry_python_client_write.models.adapter import Adapter

# TODO update the JSON string below
json = "{}"
# create an instance of Adapter from a JSON string
adapter_instance = Adapter.from_json(json)
# print the JSON string representation of the object
print(Adapter.to_json())

# convert the object into a dict
adapter_dict = adapter_instance.to_dict()
# create an instance of Adapter from a dict
adapter_from_dict = Adapter.from_dict(adapter_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


