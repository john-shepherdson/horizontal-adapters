# CatalogueValue


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**name** | **str** |  | [optional] 
**catalogue** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.catalogue_value import CatalogueValue

# TODO update the JSON string below
json = "{}"
# create an instance of CatalogueValue from a JSON string
catalogue_value_instance = CatalogueValue.from_json(json)
# print the JSON string representation of the object
print(CatalogueValue.to_json())

# convert the object into a dict
catalogue_value_dict = catalogue_value_instance.to_dict()
# create an instance of CatalogueValue from a dict
catalogue_value_from_dict = CatalogueValue.from_dict(catalogue_value_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


