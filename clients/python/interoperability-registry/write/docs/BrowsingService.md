# BrowsingService


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**total** | **int** |  | [optional] 
**var_from** | **int** |  | [optional] 
**to** | **int** |  | [optional] 
**results** | [**List[Service]**](Service.md) |  | [optional] 
**facets** | [**List[Facet]**](Facet.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.browsing_service import BrowsingService

# TODO update the JSON string below
json = "{}"
# create an instance of BrowsingService from a JSON string
browsing_service_instance = BrowsingService.from_json(json)
# print the JSON string representation of the object
print(BrowsingService.to_json())

# convert the object into a dict
browsing_service_dict = browsing_service_instance.to_dict()
# create an instance of BrowsingService from a dict
browsing_service_from_dict = BrowsingService.from_dict(browsing_service_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


