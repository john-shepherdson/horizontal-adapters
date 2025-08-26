# PagingInteroperabilityRecord


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[InteroperabilityRecord]**](InteroperabilityRecord.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_interoperability_record import PagingInteroperabilityRecord

# TODO update the JSON string below
json = "{}"
# create an instance of PagingInteroperabilityRecord from a JSON string
paging_interoperability_record_instance = PagingInteroperabilityRecord.from_json(json)
# print the JSON string representation of the object
print(PagingInteroperabilityRecord.to_json())

# convert the object into a dict
paging_interoperability_record_dict = paging_interoperability_record_instance.to_dict()
# create an instance of PagingInteroperabilityRecord from a dict
paging_interoperability_record_from_dict = PagingInteroperabilityRecord.from_dict(paging_interoperability_record_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


