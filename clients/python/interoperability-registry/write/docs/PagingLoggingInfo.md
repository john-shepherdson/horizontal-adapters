# PagingLoggingInfo


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[LoggingInfo]**](LoggingInfo.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_logging_info import PagingLoggingInfo

# TODO update the JSON string below
json = "{}"
# create an instance of PagingLoggingInfo from a JSON string
paging_logging_info_instance = PagingLoggingInfo.from_json(json)
# print the JSON string representation of the object
print(PagingLoggingInfo.to_json())

# convert the object into a dict
paging_logging_info_dict = paging_logging_info_instance.to_dict()
# create an instance of PagingLoggingInfo from a dict
paging_logging_info_from_dict = PagingLoggingInfo.from_dict(paging_logging_info_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


