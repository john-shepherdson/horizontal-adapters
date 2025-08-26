# IdentifierInfo


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**identifier** | **str** |  | 
**identifier_type** | **str** |  | 

## Example

```python
from interoperability_registry_python_client_write.models.identifier_info import IdentifierInfo

# TODO update the JSON string below
json = "{}"
# create an instance of IdentifierInfo from a JSON string
identifier_info_instance = IdentifierInfo.from_json(json)
# print the JSON string representation of the object
print(IdentifierInfo.to_json())

# convert the object into a dict
identifier_info_dict = identifier_info_instance.to_dict()
# create an instance of IdentifierInfo from a dict
identifier_info_from_dict = IdentifierInfo.from_dict(identifier_info_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


