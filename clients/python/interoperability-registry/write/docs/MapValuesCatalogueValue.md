# MapValuesCatalogueValue


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**key** | **str** |  | [optional] 
**values** | [**List[CatalogueValue]**](CatalogueValue.md) |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.map_values_catalogue_value import MapValuesCatalogueValue

# TODO update the JSON string below
json = "{}"
# create an instance of MapValuesCatalogueValue from a JSON string
map_values_catalogue_value_instance = MapValuesCatalogueValue.from_json(json)
# print the JSON string representation of the object
print(MapValuesCatalogueValue.to_json())

# convert the object into a dict
map_values_catalogue_value_dict = map_values_catalogue_value_instance.to_dict()
# create an instance of MapValuesCatalogueValue from a dict
map_values_catalogue_value_from_dict = MapValuesCatalogueValue.from_dict(map_values_catalogue_value_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


