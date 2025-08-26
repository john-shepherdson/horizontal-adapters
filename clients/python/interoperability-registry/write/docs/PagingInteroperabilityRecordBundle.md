# PagingInteroperabilityRecordBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[InteroperabilityRecordBundle]**](InteroperabilityRecordBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_interoperability_record_bundle import PagingInteroperabilityRecordBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingInteroperabilityRecordBundle from a JSON string
paging_interoperability_record_bundle_instance = PagingInteroperabilityRecordBundle.from_json(json)
# print the JSON string representation of the object
print(PagingInteroperabilityRecordBundle.to_json())

# convert the object into a dict
paging_interoperability_record_bundle_dict = paging_interoperability_record_bundle_instance.to_dict()
# create an instance of PagingInteroperabilityRecordBundle from a dict
paging_interoperability_record_bundle_from_dict = PagingInteroperabilityRecordBundle.from_dict(paging_interoperability_record_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


