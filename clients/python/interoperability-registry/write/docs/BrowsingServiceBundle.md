# BrowsingServiceBundle


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[ServiceBundle]**](ServiceBundle.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.browsing_service_bundle import BrowsingServiceBundle

# TODO update the JSON string below
json = "{}"
# create an instance of BrowsingServiceBundle from a JSON string
browsing_service_bundle_instance = BrowsingServiceBundle.from_json(json)
# print the JSON string representation of the object
print(BrowsingServiceBundle.to_json())

# convert the object into a dict
browsing_service_bundle_dict = browsing_service_bundle_instance.to_dict()
# create an instance of BrowsingServiceBundle from a dict
browsing_service_bundle_from_dict = BrowsingServiceBundle.from_dict(browsing_service_bundle_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


