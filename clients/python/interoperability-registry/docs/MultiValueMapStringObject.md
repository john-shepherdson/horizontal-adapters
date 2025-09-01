# MultiValueMapStringObject


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**all** | **Dict[str, object]** |  | [optional] 
**empty** | **bool** |  | [optional] 

## Example

```python
from interoperability_registry_client.models.multi_value_map_string_object import MultiValueMapStringObject

# TODO update the JSON string below
json = "{}"
# create an instance of MultiValueMapStringObject from a JSON string
multi_value_map_string_object_instance = MultiValueMapStringObject.from_json(json)
# print the JSON string representation of the object
print(MultiValueMapStringObject.to_json())

# convert the object into a dict
multi_value_map_string_object_dict = multi_value_map_string_object_instance.to_dict()
# create an instance of MultiValueMapStringObject from a dict
multi_value_map_string_object_from_dict = MultiValueMapStringObject.from_dict(multi_value_map_string_object_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


