# Identifiers


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**original_id** | **str** |  | [optional] 
**pid** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.identifiers import Identifiers

# TODO update the JSON string below
json = "{}"
# create an instance of Identifiers from a JSON string
identifiers_instance = Identifiers.from_json(json)
# print the JSON string representation of the object
print(Identifiers.to_json())

# convert the object into a dict
identifiers_dict = identifiers_instance.to_dict()
# create an instance of Identifiers from a dict
identifiers_from_dict = Identifiers.from_dict(identifiers_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


