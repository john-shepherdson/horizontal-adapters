# LoggingInfo


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**var_date** | **str** |  | [optional] 
**user_email** | **str** |  | [optional] 
**user_full_name** | **str** |  | [optional] 
**user_role** | **str** |  | [optional] 
**type** | **str** |  | [optional] 
**comment** | **str** |  | [optional] 
**action_type** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.logging_info import LoggingInfo

# TODO update the JSON string below
json = "{}"
# create an instance of LoggingInfo from a JSON string
logging_info_instance = LoggingInfo.from_json(json)
# print the JSON string representation of the object
print(LoggingInfo.to_json())

# convert the object into a dict
logging_info_dict = logging_info_instance.to_dict()
# create an instance of LoggingInfo from a dict
logging_info_from_dict = LoggingInfo.from_dict(logging_info_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


