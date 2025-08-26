# Metadata


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**registered_by** | **str** |  | [optional] 
**registered_at** | **str** |  | [optional] 
**modified_by** | **str** |  | [optional] 
**modified_at** | **str** |  | [optional] 
**terms** | **List[str]** |  | [optional] 
**published** | **bool** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.metadata import Metadata

# TODO update the JSON string below
json = "{}"
# create an instance of Metadata from a JSON string
metadata_instance = Metadata.from_json(json)
# print the JSON string representation of the object
print(Metadata.to_json())

# convert the object into a dict
metadata_dict = metadata_instance.to_dict()
# create an instance of Metadata from a dict
metadata_from_dict = Metadata.from_dict(metadata_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


