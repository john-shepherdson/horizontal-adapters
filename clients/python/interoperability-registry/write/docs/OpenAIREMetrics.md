# OpenAIREMetrics


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**page_views** | **int** |  | [optional] 
**total_downloads** | **int** |  | [optional] 
**total_openaire_downloads** | **int** |  | [optional] 
**total_views** | **int** |  | [optional] 
**total_openaire_views** | **int** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.open_aire_metrics import OpenAIREMetrics

# TODO update the JSON string below
json = "{}"
# create an instance of OpenAIREMetrics from a JSON string
open_aire_metrics_instance = OpenAIREMetrics.from_json(json)
# print the JSON string representation of the object
print(OpenAIREMetrics.to_json())

# convert the object into a dict
open_aire_metrics_dict = open_aire_metrics_instance.to_dict()
# create an instance of OpenAIREMetrics from a dict
open_aire_metrics_from_dict = OpenAIREMetrics.from_dict(open_aire_metrics_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


