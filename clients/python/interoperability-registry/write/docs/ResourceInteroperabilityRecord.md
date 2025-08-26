# ResourceInteroperabilityRecord


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**resource_id** | **str** |  | 
**catalogue_id** | **str** |  | 
**node** | **str** |  | [optional] 
**interoperability_record_ids** | **List[str]** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.resource_interoperability_record import ResourceInteroperabilityRecord

# TODO update the JSON string below
json = "{}"
# create an instance of ResourceInteroperabilityRecord from a JSON string
resource_interoperability_record_instance = ResourceInteroperabilityRecord.from_json(json)
# print the JSON string representation of the object
print(ResourceInteroperabilityRecord.to_json())

# convert the object into a dict
resource_interoperability_record_dict = resource_interoperability_record_instance.to_dict()
# create an instance of ResourceInteroperabilityRecord from a dict
resource_interoperability_record_from_dict = ResourceInteroperabilityRecord.from_dict(resource_interoperability_record_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


