# PagingResourceInteroperabilityRecord


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ResourceInteroperabilityRecord]**](ResourceInteroperabilityRecord.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_resource_interoperability_record import PagingResourceInteroperabilityRecord

# TODO update the JSON string below
json = "{}"
# create an instance of PagingResourceInteroperabilityRecord from a JSON string
paging_resource_interoperability_record_instance = PagingResourceInteroperabilityRecord.from_json(json)
# print the JSON string representation of the object
print(PagingResourceInteroperabilityRecord.to_json())

# convert the object into a dict
paging_resource_interoperability_record_dict = paging_resource_interoperability_record_instance.to_dict()
# create an instance of PagingResourceInteroperabilityRecord from a dict
paging_resource_interoperability_record_from_dict = PagingResourceInteroperabilityRecord.from_dict(paging_resource_interoperability_record_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


