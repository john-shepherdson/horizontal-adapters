# PagingResourceInteroperabilityRecordBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ResourceInteroperabilityRecordBundle]**](ResourceInteroperabilityRecordBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_resource_interoperability_record_bundle import PagingResourceInteroperabilityRecordBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingResourceInteroperabilityRecordBundle from a JSON string
paging_resource_interoperability_record_bundle_instance = PagingResourceInteroperabilityRecordBundle.from_json(json)
# print the JSON string representation of the object
print(PagingResourceInteroperabilityRecordBundle.to_json())

# convert the object into a dict
paging_resource_interoperability_record_bundle_dict = paging_resource_interoperability_record_bundle_instance.to_dict()
# create an instance of PagingResourceInteroperabilityRecordBundle from a dict
paging_resource_interoperability_record_bundle_from_dict = PagingResourceInteroperabilityRecordBundle.from_dict(paging_resource_interoperability_record_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


