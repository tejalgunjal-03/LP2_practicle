from flask import Flask
app = Flask(__name__)
@app.route("/")
def hello():
 return "Hello from Google App Engine with Python 3!"
if __name__ == "__main__":
 app.run(host="127.0.0.1", port=8080, debug=True)
#google cloud sdk#quickstart
#gcloud --version
#gcloud init

#google cloud console-->view dashboard
#create project
#enable
#search app engine admin api --> enable
#active cloud shell
#git clone link
#rm -rf google app engine

#https://developer.salesforce.com/signup
#developer write
#setting-->setup-->developer console-->filenew-->apexclass
# tejalgunjal1019.4d3594a45285@agentforce.com.
#Tejal@1019