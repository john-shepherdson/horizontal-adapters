# ResourceHistory


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**registered_by** | **str** |  | [optional] 
**registered_at** | **str** |  | [optional] 
**modified_by** | **str** |  | [optional] 
**modified_at** | **str** |  | [optional] 
**terms** | **List[str]** |  | [optional] 
**published** | **bool** |  | [optional] 
**version** | **str** |  | [optional] 
**version_change** | **bool** |  | [optional] 
**core_version_id** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.resource_history import ResourceHistory

# TODO update the JSON string below
json = "{}"
# create an instance of ResourceHistory from a JSON string
resource_history_instance = ResourceHistory.from_json(json)
# print the JSON string representation of the object
print(ResourceHistory.to_json())

# convert the object into a dict
resource_history_dict = resource_history_instance.to_dict()
# create an instance of ResourceHistory from a dict
resource_history_from_dict = ResourceHistory.from_dict(resource_history_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


