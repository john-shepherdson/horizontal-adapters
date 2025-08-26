# PagingHelpdeskBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[HelpdeskBundle]**](HelpdeskBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.paging_helpdesk_bundle import PagingHelpdeskBundle

# TODO update the JSON string below
json = "{}"
# create an instance of PagingHelpdeskBundle from a JSON string
paging_helpdesk_bundle_instance = PagingHelpdeskBundle.from_json(json)
# print the JSON string representation of the object
print(PagingHelpdeskBundle.to_json())

# convert the object into a dict
paging_helpdesk_bundle_dict = paging_helpdesk_bundle_instance.to_dict()
# create an instance of PagingHelpdeskBundle from a dict
paging_helpdesk_bundle_from_dict = PagingHelpdeskBundle.from_dict(paging_helpdesk_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


